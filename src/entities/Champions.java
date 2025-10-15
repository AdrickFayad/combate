package entities;

public class Champions {
	private String name;
	private int life;
	private int attack;
	private int armor;
	
	
	public Champion () {
		
	}
	public Champion (String name, int life, int attack, int armor) {
		this.name = name;
		this.life = life;
		this.attack = attack;
		this.armor = armor;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getLife() {
		return life;
	}
	
	public int getAttack() {
		return attack;
	}
	public void setAttack(int attack) {
		this.attack = attack;
	}
	public int getArmor() {
		return armor;
	}
	public void setArmor(int armor) {
		this.armor = armor;
	}
	
	public void Champion (String name, int life, int damage, int armor) {
		
	}
	
	public void takeDamage () {
		damage = attack - armor;
		if (damage <=0) {
			damage = 1;
		}
	}

}
