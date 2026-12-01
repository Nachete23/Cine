void main() {
    int libres = 0;
    int[][] butacas = new int[4][5];
    for(int i = 0; i <butacas.length; i++){
        System.out.println();
        for (int j = 0; j< butacas[i].length;i++){
            butacas[i][j] = 1;
            System.out.print(butacas[i][j]+ " ");
        }
    }
}

