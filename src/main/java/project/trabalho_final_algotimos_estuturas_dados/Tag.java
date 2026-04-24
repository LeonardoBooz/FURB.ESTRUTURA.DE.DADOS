/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.trabalho_final_algotimos_estuturas_dados;

import static project.trabalho_final_algotimos_estuturas_dados.TipoTag.*;

/**
 *
 * @author Leonardo Booz
 */
public class Tag implements Comparable<Tag>{
    private String tag;
    private String fullTag;
    private TipoTag tipo;
    private final String[] sigletonTag = {
        "meta", "base", "br", "col", "command", "embed", "hr", "img", "input", 
        "link", "param", "source", "!DOCTYPE"
    };
    
    public Tag(String tag){
        setFullTag(tag);
        setTag(tag);
    }
    
    public boolean eTagFinal(){
        return getFullTag().trim().startsWith("</");
    }
    
    public boolean eTagSingleton(){
        
        if (getFullTag().contains("--")){
            return true;
        }
        
        for (String e : sigletonTag){
            if (e.equalsIgnoreCase(getTag())){
                return true;
            }
        }
        
        return false;
    }
    
    public boolean compara(Tag o){
        return getTag().equalsIgnoreCase(o.getTag());
    }

    public String getTag() {
        return tag;
    }
    
    public void setTag(String tag) {
        tag = tag.replaceAll("<", "")
                 .replaceAll(">", "")
                 .trim()
                 .split(" ")[0]
                 .replace("/", "");
        this.tag = tag;
    }
    
    public String getFullTag() {
        return fullTag;
    }

    public void setFullTag(String inputText) {
        this.fullTag = inputText;
    }

    public TipoTag getTipo() {
        return tipo;
    }

    public void setTipo(TipoTag tipo) {
        this.tipo = tipo;
    }

    @Override
    public int compareTo(Tag o) {
        
        if(getTipo() == SINGLETON){
            return 0;
        }
        
        else if (!compara(o)){
            return 0;
        }
        
        else if (eTagFinal() && o.eTagFinal()){
            return 0;
        }
        
        else if(eTagFinal() && !o.eTagFinal()){
            return -1;
        }
        
        else if(!eTagFinal() && o.eTagFinal()){
            return 1;
        }
        
        else {
            throw new RuntimeException("Situacao não mapeada\n esta Tag" + toString() + "\nTag comparada" + o.toString());
        }
        
    }
    
    @Override
    public String toString(){
        String textoSaida = getFullTag();
        
        if (getTipo() == COMECO){
            textoSaida += "É tag comeco";
        }
        if (getTipo() == FIM){
            textoSaida += "É tag final";
        }
        
        if (getTipo() == SINGLETON){
            textoSaida += "É tag singleton";
            
        }
        
        return textoSaida;
    }
    
    
    
}
