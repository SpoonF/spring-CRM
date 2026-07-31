import type { ClientInterface } from "../../entity/client";
import store from "../../store";
import BaseForm from "../../components/form/base_form";


export default function ClientsCreatePage(){

    const validate = (client: ClientInterface, setErrors: any): boolean => {
        const newErrors: Partial<ClientInterface> = {};
        
        if (!client.name.trim()) {
            newErrors.name = 'Имя обязательно'
        };

        if (!client.phone.trim()) {
            newErrors.phone = 'Телефон обязательно'
        };

        setErrors(newErrors);
        return Object.keys(newErrors).length === 0;
    };

  

    return (
        <>
            <h1>Add Client</h1>
           
           <div>
                <BaseForm<ClientInterface>
                    action={store.apiPath + "/clients"}
                    defaultData={{
                        name: "",
                        phone: ""
                    }}
                    method="POST"
                    validator={validate}
                    onSucces={() => store.router.navigate("/clients")}
                    />

           </div>
        </>
    );
}