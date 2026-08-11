import type { ClientInterface } from "../../entity/client";
import store from "../../store";
import BaseForm from "../../components/form/base_form";
import { Validator } from "../../validator";

interface params {
    id?: any
}

export default function ClientFormPage({ id }: params){

    const validate = new Validator<ClientInterface>();
    const phoneRegex = new RegExp(/(^8|7|\+7)((\d{10})|(\s\(\d{3}\)\s\d{3}\s\d{2}\s\d{2}))/);

    validate.addRules({
        attributeName: 'name',
        rules: [
            {
                check: (value: string) => value.trim() !== '',
                errorMessage: 'Имя обязательно'
            }
        ]
    });
    validate.addRules({
        attributeName: 'phone',
        rules: [
            {
                check: (value: string) => value.trim() !== '',
                errorMessage: 'Телефон обязательно'
            },
            {
                check: (value: string) => phoneRegex.test(value),
                errorMessage: 'Некорректно указан номер'
            }
        ]
    })

    return (
        <>
            <h1>{store.router.getRouteName()}</h1>
           
            <div>
                <BaseForm<ClientInterface>
                    action={store.apiPath + '/clients' + (id ? ('/' + id) : '')}
                    isLoadData={!!id}
                    defaultData={{
                        name: '',
                        phone: ''
                    }}
                    method={!!id ? "PUT" : "POST"}
                    validator={validate}
                    onSuccess={() => store.router.navigate("/clients")}
                    />

            </div>
        </>
    );
}