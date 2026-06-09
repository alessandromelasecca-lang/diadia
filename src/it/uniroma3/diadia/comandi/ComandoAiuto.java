package it.uniroma3.diadia.comandi;

import it.uniroma3.diadia.Partita;
import it.uniroma3.diadia.IO;

import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class ComandoAiuto extends AbstractComando {

    @Override
    public void esegui(Partita partita, IO io) {
        io.mostraMessaggio("I comandi disponibili sono:");
        
        // Recuperiamo i nomi tramite ispezione della cartella del package
        List<String> comandiDisponibili = getNomiComandiDaPackage();
        
        for (String nomeComando : comandiDisponibili) {
            io.mostraMessaggio(nomeComando + " ");
        }
    }

    private List<String> getNomiComandiDaPackage() {
        List<String> elencoComandi = new ArrayList<>();
        
        try {
            // Troviamo il percorso del package corrente
            String nomePackage = this.getClass().getPackage().getName();
            String percorsoPackage = nomePackage.replace('.', '/');
            URL urlCartella = this.getClass().getClassLoader().getResource(percorsoPackage);
            
            if (urlCartella != null) {
                File cartella = new File(urlCartella.getFile());
                File[] fileNelPackage = cartella.listFiles();
                
                if (fileNelPackage != null) {
                    for (File file : fileNelPackage) {
                        String nomeFile = file.getName();
                        
                        // Filtriamo solo i file che iniziano con "Comando" e finiscono con ".class"
                        // ed escludiamo file strani o l'interfaccia/astratta stessa (se necessario)
                        if (nomeFile.startsWith("Comando") && nomeFile.endsWith(".class") 
                            && !nomeFile.equals("Comando.class") && !nomeFile.equals("ComandoNonValido.class")) {
                            
                            // Estraiamo la parola (es. da "ComandoVai.class" a "vai")
                            String nomeComando = nomeFile.substring(7, nomeFile.length() - 6);
                            nomeComando = Character.toLowerCase(nomeComando.charAt(0)) + nomeComando.substring(1);
                            
                            elencoComandi.add(nomeComando);
                        }
                    }
                }
            }
        } catch (Exception e) {
            // Se c'è un errore di lettura (es. permessi) ignoriamo e ritorniamo lista vuota
            System.err.println("Impossibile caricare i comandi dinamicamente.");
        }
        
        return elencoComandi;
    }

    @Override
    public String getNome() { 
        return "aiuto"; 
    }
}