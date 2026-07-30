import { useState, type ChangeEvent, type SubmitEvent } from "react";
import type { ClientType } from "../../entity/client";
import { Button, TextField } from "@mui/material";
import store from "../../store";


export default function ClientsCreatePage(){
    const [client, setClient] = useState<ClientType>({
        name: "",
        phone: "",
    });

    const [errors, setErrors] = useState<Partial<ClientType>>({});

    const handleChange = (e: ChangeEvent<HTMLInputElement>) => {
        const { name, value } = e.target;
        setClient((prev) => ({
            ...prev,
            [name]: value
        }));

        setErrors((prev) => ({ ...prev, [name]: '' }));
    }

    const validate = (): boolean => {
        const newErrors: Partial<ClientType> = {};
        
        if (!client.name.trim()) {
            newErrors.name = 'Имя обязательно'
        };

        if (!client.phone.trim()) {
            newErrors.phone = 'Телефон обязательно'
        };

        setErrors(newErrors);
        return Object.keys(newErrors).length === 0;
    };

    const handleSubmit = (e: SubmitEvent<HTMLFormElement>) => {
        e.preventDefault();
        if (validate()) {
            fetch(store.apiPath + '/clients', {
                method: "POST",
                body: JSON.stringify(client),
                headers: {
                    'Content-Type': 'application/json'
                }
            }).then(response => {
                if(response.ok) {
                    store.router.navigate('/clients')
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
    }

  

    return (
        <>
            <h1>Add Client</h1>
           
           <div>
                <form onSubmit={handleSubmit}>
                    <TextField 
                        fullWidth
                        label="Name"
                        name="name"
                        value={client.name} 
                        onChange={handleChange}
                        error={!!errors.name}
                        helperText={errors.name}
                        required/>
                    <TextField 
                        fullWidth
                        label="Phone"
                        name="phone"
                        value={client.phone} 
                        onChange={handleChange}
                        error={!!errors.phone}
                        helperText={errors.phone}
                        required/>
                    <Button
                        type="submit" 
                        variant="contained" 
                        size="large"
                        fullWidth
                    >Отпрвит</Button>
                </form>
           </div>
        </>
    );
}