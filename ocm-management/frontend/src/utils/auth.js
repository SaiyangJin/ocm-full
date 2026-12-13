import { useCookies } from "@vueuse/integrations";
const cookies = useCookies();

export const saveTokenToCookie = (token) => {
  cookies.set("token", token);
};

export const getTokenFromCookie = () => {
  return cookies.get("token");
};

export function removeTokenFromCookie() {
  cookies.remove("token");
}
