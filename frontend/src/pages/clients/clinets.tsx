import { useState, useEffect } from "react";
import store from "../../store";
import type { ClientType } from "../../entity/client";
import Table from '@mui/material/Table';
import TableBody from '@mui/material/TableBody';
import TableCell from '@mui/material/TableCell';
import TableContainer from '@mui/material/TableContainer';
import TableHead from '@mui/material/TableHead';
import TableRow from '@mui/material/TableRow';
import Paper from '@mui/material/Paper';

async function load(path: string, setData: (value: any) => void, setLoading: (value: any) => void, setError: (value: any) => void, cancelled: boolean) {
    try {
        setLoading(true);
        setError(null);

        const res = await fetch(store.apiPath + path);
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        const json = await res.json();

        if (!cancelled) setData(json);
    } catch (e: any) {
        if (!cancelled) setError(e.message ?? "Unknown error");
    } finally {
        if (!cancelled) setLoading(false);
    }
}


export default function ClientsPage(){
    const [data, setData] = useState<ClientType[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        let cancelled = false;

        load('/clients', setData, setLoading, setError, cancelled);
        return () => { cancelled = true; };
    }, []);

    return (
        <>
            <h1>Clients</h1>
            {loading ? <div>Loading...</div> : null }
            {error ? <div>Error: {error}</div> : null }
            {!loading ?
                <TableContainer component={Paper}>
                    <Table sx={{ minWidth: 650 }} aria-label="simple table">
                        <TableHead>
                            <TableRow>
                                <TableCell>Dessert (100g serving)</TableCell>
                                <TableCell align="right">Calories</TableCell>
                                <TableCell align="right">Fat&nbsp;(g)</TableCell>
                                <TableCell align="right">Carbs&nbsp;(g)</TableCell>
                                <TableCell align="right">Protein&nbsp;(g)</TableCell>
                            </TableRow>
                        </TableHead>
                        <TableBody>
                        {data.map((item) => (
                            <TableRow
                            key={item.id}
                            sx={{ '&:last-child td, &:last-child th': { border: 0 } }}
                            >
                                <TableCell component="th" scope="row">{item.id}</TableCell>
                                <TableCell align="right">{item.name}</TableCell>
                                <TableCell align="right">{item.phone}</TableCell>
                            </TableRow>
                        ))}
                        </TableBody>
                    </Table>
                    </TableContainer>
                // <Table colls={3}>
                //     <TableRow>
                //         <TableCell>Id</TableCell>
                //         <TableCell>Name</TableCell>
                //         <TableCell>Phone</TableCell>
                //     </TableRow>
                //     {data.map((item, i) => 
                //         <TableRow key={i}>
                //             <TableCell>{item.id}</TableCell>
                //             <TableCell>{item.name}</TableCell>
                //             <TableCell>{item.phone}</TableCell>
                //         </TableRow>
                //     )}
                // </Table> 
                : null }

                
        </>
    );
}