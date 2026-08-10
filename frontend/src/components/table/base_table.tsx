import { useState, useEffect } from "react";
import Table from '@mui/material/Table';
import TableBody from '@mui/material/TableBody';
import TableCell from '@mui/material/TableCell';
import TableContainer from '@mui/material/TableContainer';
import TableHead from '@mui/material/TableHead';
import TableRow from '@mui/material/TableRow';
import Paper from '@mui/material/Paper';
import type { Entity } from "../../entity/entity";

interface BaseTableProps {
    path: string,
    columns: string[],
    actions?: (id: number) => any
}


export default function BaseTable<T extends Entity>({ path, columns, actions } : BaseTableProps){
    const [data, setData] = useState<T[]>([]);
    const [loading, setLoading] = useState(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        let cancelled = false;
        const load = async () => {
            try {
                setLoading(true);
                setError(null);

                const res = await fetch(path);
                if (!res.ok) throw new Error(`HTTP ${res.status}`);
                const json = await res.json();

                if (!cancelled) setData(json);
            } catch (e: any) {
                if (!cancelled) setError(e.message ?? "Unknown error");
            } finally {
                if (!cancelled) setLoading(false);
            }
        }

        load();
        return () => { cancelled = true; };
    }, []);

    return (
        <>
            {loading ? <div>Loading...</div> : null }
            {error ? <div>Error: {error}</div> : null }
            {!loading ?
                <TableContainer component={Paper}>
                    <Table sx={{ minWidth: 650 }} aria-label="simple table">
                        <TableHead>
                            <TableRow>
                                {columns.map((name) => (
                                    <TableCell>{name}</TableCell>
                                ))}
                                {actions ? <TableCell>Действия</TableCell> : null}
                            </TableRow>
                        </TableHead>
                        <TableBody>
                        {data.map((item) => (
                            <TableRow
                            key={item.id}
                            sx={{ '&:last-child td, &:last-child th': { border: 0 } }}
                            >
                                {Object.entries(item).filter(entry => columns.includes(entry[0]) ).map(value => {
                                    return (
                                        <TableCell>{value[1]}</TableCell>
                                    )
                                })}

                                {actions && item.id ? <TableCell>{actions(item.id)}</TableCell> : null}
                            </TableRow>
                        ))}
                        </TableBody>
                    </Table>
                    </TableContainer>
                : null }

                
        </>
    );
}