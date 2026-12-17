public class Question {
    int id;
    String question;
    String opt1;
    String opt2;
    String opt3;
    String opt4;
    String answer;

    public Question(int id, String question, String opt1, String opt2, String opt3, String opt4, String answer) {
        this.id = id;
        this.question = question;
        this.opt1 = opt1;
        this.opt2 = opt2;
        this.opt3 = opt3;
        this.opt4 = opt4;
        this.answer = answer;
    }
    public int getid() {
        return id;
    }
    public void setid(int id) {
        this.id = id;
    }
    public String getquestion() {
        return question;
    }
    public void setquestion(String question) {
        this.question = question;
    }
    public String opt1(){
        return opt1;
    }
    public String getopt1(){
        return opt1;
    }
    public void setopt1(String opt1){
        this.opt1=opt1;
    }
    public String opt2(){
        return opt2;
    }
    public String getopt2(){
        return opt2;
    }
    public void setopt2(String opt2){
        this.opt2=opt2;
    }
    public String opt3(){
        return opt3;
    }
    public String getopt3(){
        return opt3;
    }
    public void setopt3(String opt3){
        this.opt3=opt3;
    }
    public String opt4(){
        return opt4;
    }
    public String getopt4(){
        return opt4;
    }
    public void setopt4(String opt4){
        this.opt4=opt4;
    }
    public String answer(){
        return answer;
    }
    public void setanswer(String answer){
        this.answer=answer;
    }
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", question='" + question + '\'' +
                ", opt1='" + opt1 + '\'' +
                ", opt2='" + opt2 + '\'' +
                ", opt3='" + opt3 + '\'' +
                ", opt4='" + opt4 + '\'' +
                ", answer='" + answer + '\'' +
                '}';
    }

}
