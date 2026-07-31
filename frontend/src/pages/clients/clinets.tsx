import store from "../../store";
import BaseTable from "../../components/table/base_table";

export default function ClientsPage(){

    return (
        <>
            <h1>Clients</h1>
            <BaseTable 
                path={store.apiPath + '/clients'} 
                columns={['id', 'name', 'phone']}/>
        </>
    );
}