public class mot_dict{
    private String mot;
    private String def;
    public mot_dict(String mot, String def){
        this.mot=mot;
        this.def=def;
    }
    public String getMot(){
        return mot;
    }
    public String getdef(){
        return def;
    }
    public void setMot(String ch){
        mot=ch;
    }
    public void setdef(String ch){
        def=ch;
    }
    public String toString(){
        return mot +"="+def;
    }
    public  boolean synonyme(String ch){
        return this.def==ch;
    }
    public  boolean synonyme(mot_dict m){
        return this.def==m.def;
    }
}