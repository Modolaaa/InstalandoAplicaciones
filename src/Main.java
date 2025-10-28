class Main {
    public static void main(String[] args) {
        System.out.println(instalandoAplicacionesBruteForce(10,100, new int[]{42,2,50,10,1,50,30,24,18,23}));
        System.out.println(instalandoAplicacionesSlidingWindow(10,100, new int[]{42,2,50,10,1,50,30,24,18,23}));
    }

    public static int instalandoAplicacionesBruteForce(int cantApps, int tamApp, int [] apps){

        int max = cantApps;
        boolean solEncontrada = false;

        for(int i = 0; i<apps.length;i++){

            int contador = 0;
            int sum = 0;
            int j = i;

            while(j<apps.length && sum<tamApp && contador<max){
                sum += apps[j];
                contador++;
                j++;
            }
            if(sum>=tamApp){
                max=contador;
                solEncontrada = true;
            }
        }
        return solEncontrada? max : -1;
    }

    public static int instalandoAplicacionesSlidingWindow(int cantApps, int tamApp, int[] apps){

        int izquierda = 0, sum = 0;
        int minApp = Integer.MAX_VALUE;

        for(int derecha = 0; derecha<cantApps; derecha++){
            sum+= apps[derecha];

            while(sum>=tamApp){
                minApp =    Math.min(minApp, derecha - izquierda +1);
                sum-= apps[izquierda];
                izquierda++;
            }
        }
        return minApp == Integer.MAX_VALUE? -1 : minApp;
    }

}