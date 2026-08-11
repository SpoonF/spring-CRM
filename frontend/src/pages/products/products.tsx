import BaseTable from "../../components/table/base_table";
import store from "../../store";

export default function ProductsPage() {
    return (
        <>
            <h1>{store.router.getRouteName()}</h1>
            <BaseTable 
                path={store.apiPath + '/products'} 
                columns={['id', 'name', 'price']}/>
        </>
    )
}