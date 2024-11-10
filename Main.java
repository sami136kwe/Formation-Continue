public class Main {
    public static void main(String[] args) throws Exception {

        if (args.length < 2) {
            System.out.println("Invalid arguments");
            System.exit(1);
        }

        ParseurJSON json = new ParseurJSON(args[0], args[1]);
        json.initializeJSON();
        //json.afficherResultats();
        System.out.println(json.getAttributEntree("heures_transferees_du_cycle_precedent"));
        json.sauvegarderFicherResultat();
    }
}