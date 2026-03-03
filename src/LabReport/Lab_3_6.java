package LabReport;

class EncapsulateSimpleInterest{
        private float principal;
        private float rate;
        private float time;

        public void setPrincipal(float principal){
            this.principal=principal;
        }
        public float getPrincipal(){
            return principal;
        }
        public void setRate(float rate){
            this.rate=rate;
        }
        public float getRate(){
            return rate;
        }
        public void setTime(float time){
            this.time=time;
        }
        public float getTime(){
            return time;
        }
        public float calculation(){
            return (principal*time*rate)/100;
        }

}
public class Lab_3_6 {
    public static void main(String[] args) {
     EncapsulateSimpleInterest e =new EncapsulateSimpleInterest();
     e.setPrincipal(10000);
     e.setRate(10);
     e.setTime(4);
        System.out.println("Total is : "+e.calculation());
    }
}
