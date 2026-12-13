import nProgress from "nprogress";
import "#/nprogress/nprogress.css";

nProgress.configure({
  showSpinner: false,
});

export const startNProgress = () => {
  nProgress.start();
};
export const endNProgress = () => {
  nProgress.done();
};
