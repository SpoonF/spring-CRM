import store from "../../store";
import BaseForm from "../../components/form/base_form";
import type { ProductInterface } from "../../entity/product";
import { Validator } from "../../validator";


export default function ProductFormPage(){

    const validate = new Validator<ProductInterface>();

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
        attributeName: 'price',
        rules: [
            {
                check: (value: number) => value >= 0,
                errorMessage: 'Стоимость товара не может быть меньше 0'
            }
        ]
    })

  

    return (
        <>
            <h1>{store.router.getRouteName()}</h1>
           
            <div>
                <BaseForm<ProductInterface>
                    action={store.apiPath + "/products"}
                    defaultData={{
                        name: "",
                        price: 0
                    }}
                    method="POST"
                    validator={validate}
                    onSuccess={() => store.router.navigate("/products")}
                    />

            </div>
        </>
    );
}