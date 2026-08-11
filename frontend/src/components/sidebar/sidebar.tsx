import store from "../../store"
import "./style.css"

export default function Sidebar() {
    const routes = store.router.getRouteList();

    return (
        <div className="sidebar">
            { routes.map((route, i) => 
                <button onClick={() => store.router.navigate(route.getPathname())} key={i}>{route.getName()}</button>
            ) }
        </div>
    )
}