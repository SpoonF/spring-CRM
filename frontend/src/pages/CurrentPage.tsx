
import { useEffect, useState } from "react";
import store from "../store";

function useRouterTick() {
  const [, forceRender] = useState(0);

  useEffect(() => {
    // подписываемся на изменения роутера
    const unsubscribe = store.router.subscribe(() => {
      forceRender(x => x + 1);
    });

    // слушаем back/forward
    const onPopState = () => store.router.handlePopState();
    window.addEventListener("popstate", onPopState);

    // initial render уже будет ок, но обработчик popstate нужен
    return () => {
      unsubscribe();
      window.removeEventListener("popstate", onPopState);
    };
  }, []);

  return null;
}


export default function CurrentPage() {
  useRouterTick();

  const CurrentPage = store.router.getCurrentPage();

  const params = store.router.getParams();

  return (
    <>
      {CurrentPage ? <CurrentPage {...params}/> : null}
    </>
  )
}