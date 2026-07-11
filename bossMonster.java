public class bossMonster extends monster{
    //properties of the bossMonster class
    int specialAttack;
    public bossMonster(String mName, int mHealth, int mAttack, int specialAttack){
        super(mName, mHealth, mAttack);
        this.specialAttack = specialAttack;
    }
}