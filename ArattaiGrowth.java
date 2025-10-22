//Alberto Estevao Santos Sardinha matricula:32519140
public class Main 
	public class ArattaiGrowth {

        public static void main(String[] args) {
        
        System.out.println("=== Análise de Crescimento do Arattai (7 dias) ===");
        System.out.println();

       
        int[] downloadsDiarios = {850000, 1050000, 1100000, 950000, 1200000, 1000000, 850000};
        
        String[] diasDaSemana = {"Dom", "Seg", "Ter", "Qua", "Qui", "Sex", "Sáb"};

        
        NumberFormat nf = NumberFormat.getNumberInstance(new Locale("pt", "BR"));
        
        
        
        long somaTotal = 0;
       
        for (int download : downloadsDiarios) {
            somaTotal += download;
        }
        
        
        System.out.println("[R2] Total de Downloads na Semana: " + nf.format(somaTotal));
        System.out.println();
        
        System.out.println("[R3] Análise de Extremos:");

        int picoDownloads = downloadsDiarios[0];
        String diaPico = diasDaSemana[0];
        
        int minimoDownloads = downloadsDiarios[0];
        String diaMinimo = diasDaSemana[0];
        
        
        for (int i = 0; i < downloadsDiarios.length; i++) {
            int downloads = downloadsDiarios[i];
            String dia = diasDaSemana[i];
            
           
            if (downloads > picoDownloads) {
                picoDownloads = downloads;
                diaPico = dia;
            }
            
           
            if (downloads < minimoDownloads) {
                minimoDownloads = downloads;
                diaMinimo = dia;
            }
             }
        
        
        System.out.println("Dia de Pico de Downloads: " + diaPico + " com " + nf.format(picoDownloads) + " downloads.");
        
        System.out.println("Dia de Mínimo de Downloads: " + diaMinimo + " com " + nf.format(minimoDownloads) + " downloads.");
        System.out.println();
        
        
        final int META_DIARIA = 1000000;
        
        System.out.println("[R4] Análise de Metas (Meta Diária: " + nf.format(META_DIARIA) + "):");
        
        
        int diasAcimaDaMeta = 0;
        
        
        for (int i = 0; i < downloadsDiarios.length; i++) {
            String dia = diasDaSemana[i];
            int downloads = downloadsDiarios[i];
            
            
            if (downloads > META_DIARIA) {
                diasAcimaDaMeta++;
                System.out.println("  > " + dia + ": SUCESSO! (" + nf.format(downloads) + " downloads)");
            } else {
                 
                 String status = (downloads == META_DIARIA) ? "Não atingiu." : "Não atingiu.";
                 System.out.println("  > " + dia + ": " + status + " (" + nf.format(downloads) + " downloads)");
            }
        }
        
        System.out.println();
        
        System.out.println("[Relatório Final] O Arattai superou a meta diária em " + diasAcimaDaMeta + " dias esta semana.");
    }
}