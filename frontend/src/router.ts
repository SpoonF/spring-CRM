export interface RouteOptions { 
    hidden?: boolean
}
export class Route {
    constructor(
        private name: string,
        private pathname: string,
        private component: (arg: any) => React.JSX.Element,
        private childrens: Route[] = [],
        private options: RouteOptions = {},
    ){};
    public getName() {
        return this.name;
    }
    public getPathname() {
        return this.pathname;
    }
    public setPathname(pathname: string) {
        this.pathname = pathname;
    }
    public getComponent() {
        return this.component;
    }
    public getChildrens() {
        return this.childrens;
    }
    public setChildrens(childrens: Route[]) {
        this.childrens = childrens;
    }
    public *getParams() {
        const regex = /{([^}]*)}/g;
        let match;

        while((match = regex.exec(this.pathname)) !== null) {
            yield match;
        }
    }
    public getOptions() {
        return this.options;
    }
}

// type RouteParams = {
//     name?: string,
//     path?: string[],
// }

export class Router {
    private currentPathname: string;
    private listeners = new Set<() => void>();
    private shadowRoutes: Route[] = [];
    private currentParams: any = {};
    private currentRouteName?: string;

    
    
    constructor(
        private routes: Route[] = []
    ) {
        this.currentPathname = window.location.pathname;
        this.shadowRoutes = this.initRouteList(this.routes);
    }

    private notify() {
        for (const l of this.listeners) l();
    }

    private initRouteList(routes: Route[]): Route[] {
        let resulte: Route[] = []
        routes.forEach((route) => {
            resulte.push(route);
            if(route.getChildrens()) {
                route.setChildrens(route.getChildrens().map((child) => {
                    child.setPathname(route.getPathname()+child.getPathname())
                    return child;
                }))
                resulte = [
                    ...resulte,
                    ...this.initRouteList(route.getChildrens())
                ] 
            }
        })

        return resulte;
    }

    public subscribe(listener: () => void) {
        this.listeners.add(listener);
        return () => this.listeners.delete(listener);
    }

    // private search(routes: Route[], params: RouteParams): Route | null {
    //     for (const route of routes) {
    //         if(params.name && params.name === route.getName()) {
    //             return route;
    //         }

    //         if(params.path && params.path[0] === route.getPathname()) {
    //             if(route.getChildrens().length === 0 || params.path.length === 1) {
    //                 return route;
    //             }

    //             this.search(route.getChildrens(), params);
    //         }
    //     }

    //     return null;
    // }

    public getRouteList() {
        return this.shadowRoutes.filter(route => !route.getOptions().hidden);
    }
    public getCurrentPage() : ((arg: any) => React.JSX.Element) | null{
        // const curentRoute = this.search(this.routes, { path:  this.currentPathname.split('/').filter((item) => item !== "").map((item) => '/' + item) })

        const curentRoute = this.shadowRoutes.find(route => this.checkIsRoute(route));
        this.currentRouteName = curentRoute?.getName();
        return curentRoute ? curentRoute.getComponent() : null;
    };

    private checkIsRoute(route: Route) {
        const regex = /{([^}]*)}/g;
        const patternSegments = route.getPathname().split('/').filter(Boolean);
        const pathSegments = this.currentPathname.split('/').filter(Boolean);

        if(patternSegments.length !== pathSegments.length) {
            return false;
        }

        this.currentParams = {};

        for (let i = 0; i < patternSegments.length; i++) {
            let match;
            if(match = regex.exec(patternSegments[i])) {
                this.currentParams[match[1]] = pathSegments[i];
            } else if(patternSegments[i] !== pathSegments[i]) {
                return false;
            }
        }

        return true;
    }
    public navigate(path: string) {
        this.currentPathname = path;
        window.history.pushState('','',this.currentPathname);
        this.notify();
    }
    public handlePopState() { 
        this.currentPathname = window.location.pathname;
        this.notify();
    }

    public getParams() {
        return this.currentParams;
    }
    public isParams(): boolean {
        return Boolean(Object.keys(this.currentParams));
    }

    public getRouteName() {
        return this.currentRouteName;
    }
}