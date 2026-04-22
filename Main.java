void main() {
    Video v[] = new Video[3];
    v[0] = new Video("OLA");
    v[1] = new Video("Mundo");
    Gafanhoto g[] = new Gafanhoto[3];
    g[0] = new Gafanhoto("Gabriel", 19, "M", "Minha senha");



    Visualizacao v0 = new Visualizacao(g[0], v[0]);
    System.out.println(v0.toString());
    Visualizacao v1 = new Visualizacao(g[0], v[1]);
    Visualizacao v2 = new Visualizacao(g[0], v[0]);


    v1.avaliar(1);
    v1.avaliar(5);

    System.out.println(v0.getEspectador());



    System.out.println(v1.toString());
    System.out.println(v0.toString());


}
