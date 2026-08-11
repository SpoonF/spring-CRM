import { useEffect, useState, type ChangeEvent, type SubmitEvent } from "react";
import { Alert, Box, Button, Paper, TextField } from "@mui/material";
import type { Entity } from "../../entity/entity";
import type { Validator } from "../../validator";

interface BaseFormPros<T extends Entity> {
    action: string,
    method: string,
    defaultData: T,
    validator?: Validator<T>,
    onSuccess?: () => void,
    isLoadData?: boolean 
}


export default function BaseForm<T extends Entity>({ defaultData, method, validator, action, onSuccess, isLoadData = false  }: BaseFormPros<T>){
    const [data, setData] = useState<T>(defaultData);


    useEffect(() => {
        if(isLoadData) {
            fetch(action)
                .then(response => response.json())
                .then(newData => {
                    setData(newData)
                })
        }

        return;
    }, [])

    const [errors, setErrors] = useState<Partial<T>>({});
    const [serverError, setServerError] = useState<string>('');

    const handleChange = (e: ChangeEvent<HTMLInputElement>) => {
        const { name, value } = e.target;
        setData((prev) => ({
            ...prev,
            [name]: value
        }));

        setErrors((prev) => ({ ...prev, [name]: '' }));
    }

    const handleSubmit = (e: SubmitEvent<HTMLFormElement>) => {
        setServerError('');
        e.preventDefault();
        if (validator && !validator.validate(data)) {
            validator.getErrors().forEach(error => {
                error.attributeName
                setErrors((prev) => ({ ...prev, [error.attributeName]: error.errorMessage }));
            });
            return;
        }
        console.log('not error');

        fetch(action, {
            method,
            body: JSON.stringify(data),
            headers: {
                'Content-Type': 'application/json'
            }
        }).then(response => {
            if(response.ok) {
                if(onSuccess) onSuccess();
            }
            return response.json();
        }).then(data => {
            console.log(data.error)
            
            if(data.errors) {
                
                data.errors.forEach((error: any) => {
                    setErrors((prev) => ({ ...prev, [error.field]: error.defaultMessage }));
                });
            } else if(data.error) {
                setServerError(data.message);
            }
        }).catch((error) => {
            if(error) {
                setServerError(error.message);
            }
        })
    }

  

    return (
        <>
            <Paper sx={{ padding: 2 }}>
                <form onSubmit={handleSubmit}>
                    <Box sx={{ display: 'flex', flexDirection: 'column', gap: 2 }}>
                        { serverError !== '' ? <Alert variant="outlined" severity="error">{serverError}</Alert> : null }
                        {Object.keys(data).filter(key => key !== 'id').map((key) => {
                            const field = key as keyof T
                            return (
                                <TextField 
                                    key={key}
                                    fullWidth
                                    label={key}
                                    name={key}
                                    value={data[field]} 
                                    onChange={handleChange}
                                    error={!!errors[field]}
                                    helperText={errors[field] as any}
                                    required/>
                            )
                        })}
                        <Button
                            type="submit" 
                            variant="contained" 
                            size="large"
                            fullWidth
                        >Отправить</Button>
                    </Box>
                </form>
            </Paper>
        </>
    );
}