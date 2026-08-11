
import store from "../../store";
import BaseForm from "../../components/form/base_form";
import { Validator } from "../../validator";
import type { OrderInterface } from "../../entity/order";
import type { ClientInterface } from "../../entity/client";

interface params {
    id?: any
}

export default function OrderFormPage({ id }: params){

    const validate = new Validator<OrderInterface>();
    const phoneRegex = new RegExp(/(^8|7|\+7)((\d{10})|(\s\(\d{3}\)\s\d{3}\s\d{2}\s\d{2}))/);

    // validate.addRules({
    //     attributeName: 'name',
    //     rules: [
    //         {
    //             check: (value: string) => value.trim() !== '',
    //             errorMessage: 'Имя обязательно'
    //         }
    //     ]
    // });
    // validate.addRules({
    //     attributeName: 'phone',
    //     rules: [
    //         {
    //             check: (value: string) => value.trim() !== '',
    //             errorMessage: 'Телефон обязательно'
    //         },
    //         {
    //             check: (value: string) => phoneRegex.test(value),
    //             errorMessage: 'Некорректно указан номер'
    //         }
    //     ]
    // })

    return (
        <>
            <h1>{store.router.getRouteName()}</h1>
           
            <div>
                <BaseForm<OrderInterface>
                    action={store.apiPath + '/clients' + (id ? ('/' + id) : '')}
                    isLoadData={!!id}
                    defaultData={{
                        price: 0,
                        client: {} as ClientInterface,
                        
                    }}
                    method={!!id ? "PUT" : "POST"}
                    validator={validate}
                    onSuccess={() => store.router.navigate("/clients")}
                    />

            </div>
        </>
    );
}