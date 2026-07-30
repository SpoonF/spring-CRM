import { useState, type ChangeEvent, type SubmitEvent } from "react";
import type { ClientType } from "../../entity/client";
import { Button, TextField } from "@mui/material";
import store from "../../store";

interface BaseFormPros<T> {
    action: string,
    defaultData: T,
    validator?: (setError: React.Dispatch<React.SetStateAction<Partial<T>>>) => boolean,
    onSucces?: () => void
}


export default function BaseForm<T extends object>({ defaultData, validator, action, onSucces  }: BaseFormPros<T>){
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
        if (validator && !validator(setErrors)) return;

        fetch(action, {
            method: "POST",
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
                {Object.keys(data).map(key => (
                    <TextField 
                        fullWidth
                        label="Name"
                        name="name"
                        value={key in data ? data[key] : ""} 
                        onChange={handleChange}
                        error={!!errors.name}
                        helperText={errors.name}
                        required/>
                ))}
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