package uas_pbo;

public abstract class Character implements TierEval {

    // ATRIBUT SEBUAH 'KARAKTER'
    private String name;
    private RoleType role;
    private PathType path;
    private ElementType element;
    private Tier tier;
    private Integer rarity; // Wrapper class

    // CONSTRUCTOR
    public Character(
            String name,
            RoleType role,
            PathType path,
            ElementType element,
            Tier tier,
            Integer rarity
    ) {
        this.name = name;
        this.role = role;
        this.path = path;
        this.element = element;
        this.tier = tier;
        this.rarity = rarity;
    }

    // GETTER & SETTER
    public String getName() {
        return name;
    }

    public RoleType getRole() {
        return role;
    }

    public PathType getPath() {
        return path;
    }

    public ElementType getElement() {
        return element;
    }

    public Tier getTier() {
        return tier;
    }

    public void setTier(Tier tier) {
        this.tier = tier;
    }

    public Integer getRarity() {
        return rarity;
    }

    public void setRarity(Integer rarity) {
        this.rarity = rarity;
    }

    // IMPLEMENTASI INTERFACE 
    
    @Override
    public void updateTier(Tier newTier) {
        this.tier = newTier;
    }

    // ABSTRACT METHOD
    public abstract String checkMetaStatus();

    // COMMON METHOD
    public String basicInfo() {
        return name + " | "
             + rarity + " | "
             + role + " | "
             + path + " | "
             + element + " | "
             + tier;
    }
    
    // CONVERT DATA AGAR BISA DIMASUKKAN KE FILE
    public String toDataString() {
        return getClass().getSimpleName() + ";"
             + getName() + ";"
             + getRole() + ";"
             + getPath() + ";"
             + getElement() + ";"
             + getTier() + ";"
             + getRarity();
    }
}

