package LabReport;
class InvoiceItem{
    private String id;
    private String desc;
    private int qty;
    private double unitPrice;

    public InvoiceItem(String id,String desc,int qty,double unitPrice){
        this.id=id;
        this.desc=desc;
        this.qty=qty;
        this.unitPrice=unitPrice;
    }

    public String getId(){
        return id;
    }
    public String getDesc(){
        return desc;
    }
    public int getQty(){
        return qty;
    }
    public void setQty(){
        this.qty=qty;
    }
    public double getUnitPrice(){
        return unitPrice;
    }
    public void setUnitPrice(double unitPrice){
        this.unitPrice=unitPrice;
    }
    public double getTotal(){
        return unitPrice*qty;
    }
    public String toString(){
        return "InvoiceItem [id="+id+",desc="+desc+",qty="+qty+" ,unitPrice="+unitPrice+"]";
    }

}
public class Lab_3_4 {
    public static void main(String[] args) {
        InvoiceItem i=new InvoiceItem("Comb","black",2,20);
        System.out.println(i.getId());
        System.out.println(i.getDesc());
        System.out.println(i.getQty());
        System.out.println(i.getUnitPrice());
        System.out.println("Total :"+i.getTotal());
        System.out.println(i.toString());

    }
}
