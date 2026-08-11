import store from "../../store";
import BaseTable from "../../components/table/base_table";
import { Button } from "@mui/material";

export default function ClientsPage(){

    return (
        <>
            <h1>{store.router.getRouteName()}</h1>
            <BaseTable 
                path={store.apiPath + '/clients'} 
                columns={['id', 'name', 'phone']}
                actions={(id: number) => <Button onClick={() => store.router.navigate( `/clients/${id}/update`)}>Редактировать</Button>}/>
        </>
    );
}