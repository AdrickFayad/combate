package entities;

public class Champions {
	private String name;
	private int life;
	private int attack;
	private int armor;
	private int damage;
	
	public Champions () {
		
	}
	public Champions (String name, int life, int attack, int armor) {
		this.name = name;
		this.life = life;
		this.attack = attack;
		this.armor = armor;
	}
	public String getName() {
		return name;
	}

	public int getLife() {
		return life;
	}
	
	public int getAttack() {
		return attack;
	}

	public int getArmor() {
		return armor;
	}
	
	public void takeDamage (Champions other) {
		int damage = other.getAttack()- this.armor;
		if (damage <1) {
			damage = 1;
		}
		this.life -= damage;
		if (this.life <0) {
			this.life = 0;
		}
	}
	public String status() {
		if (this.life==0) {
			return name + " : " + life + " de vida (morreu)";
		} else {
			return name + " : " + life + " de vida";
		}
	}
	
	

}
