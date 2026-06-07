

public class TVinterface {
    public static void main(String[] rgs){
       //Remote remote;//valid
       //new Remote(); //invalid

       // Remote remote = new Remote(); invalid

        Remote remote = new television();
        remote.powerOn();
        remote.volumeUp();
        remote.volumeDown();
        remote.powerOff();

        System.out.println("_________________________________");


        television t1 =new television();
        t1.powerOn();
        t1.volumeUp();
        t1.volumeDown();
        t1.powerOff();
    }
}

interface Remote{
    abstract public void powerOn();
    abstract public void powerOff();
    abstract public void volumeUp();
    abstract public void volumeDown();
}

class television implements Remote {

    @Override
    public void powerOn() {
        System.out.println("Power On");
    }

    @Override
    public void powerOff() {
        System.out.println("Power Off");
    }

    @Override
    public void volumeUp() {
        System.out.println("Volume Up");
    }

    @Override
    public void volumeDown() {
        System.out.println("Volume Down");
    }
}
