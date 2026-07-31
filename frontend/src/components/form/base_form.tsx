import { useState, type ChangeEvent, type SubmitEvent } from "react";
import { Button, TextField } from "@mui/material";
import type { Entity } from "../../entity/entity";
import type { Validator } from "../../validator";

interface BaseFormPros<T extends Entity> {
    action: string,
    method: string,
    defaultData: T,
    // validator?: (
    //     formData: T,
    //     setError: React.Dispatch<React.SetStateAction<Partial<T>>>   
    // ) => boolean,
    validator?: Validator<T>,
    onSucces?: () => void
}


export default function BaseForm<T extends Entity>({ defaultData, method, validator, action, onSucces  }: BaseFormPros<T>){
    const [data, setData] = useState<T>(defaultData);

    const [errors, setErrors] = useState<Partial<T>>({});

    const handleChange = (e: ChangeEvent<HTMLInputElement>) => {
        const { name, value } = e.target;
        setData((prev) => ({
            ...prev,
            [name]: value
        }));

        setErrors((prev) => ({ ...prev, [name]: '' }));
    }

    const handleSubmit = (e: SubmitEvent<HTMLFormElement>) => {
        e.preventDefault();
        if (validator && !validator(data, setErrors)) return;

        fetch(action, {
            method: method,
            body: JSON.stringify(data),
            headers: {
                'Content-Type': 'application/json'
            }
        }).then(response => {
            if(response.ok) {
                if(onSucces) onSucces();
            }
            return response.json();
        }).then(data => {
            
            if(data.errors) {
                data.errors.forEach((error: any) => {
                    setErrors((prev) => ({ ...prev, [error.field]: error.defaultMessage }));
                });
            }
        }).catch((error) => {
            // console.log(error);
        })
    }

  

    return (
        <>
           <form onSubmit={handleSubmit}>
                {Object.keys(data).map((key) => {
                    const field = key as keyof T
                    return (
                        <TextField 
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
                >Отпрвит</Button>
            </form>
        </>
    );
}