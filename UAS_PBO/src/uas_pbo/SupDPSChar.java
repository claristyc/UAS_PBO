package uas_pbo;

public class SupDPSChar extends Character {
    
    public SupDPSChar(
            String name,
            PathType path,
            ElementType element,
            Tier tier,
            Integer rarity
    ) {
        // Role dipastikan SUPPORT_DPS
        super(name, RoleType.SUPPORT_DPS, path, element, tier, rarity);
    }

    // IMPLEMENTASI isMeta()
    @Override
    public boolean isMeta() {
        // Support DPS masih dianggap meta sampai tier menengah
        return getTier() == Tier.T0
            || getTier() == Tier.T0_5
            || getTier() == Tier.T1
            || getTier() == Tier.T2;
    }

    // IMPLEMENTASI checkMetaStatus()
    @Override
    public String checkMetaStatus() {

        switch (getTier()) {
            case T0:
            case T0_5:
                return "Apex Support DPS ";

            case T1:
                return "Strong Support DPS";

            case T2:
                return "Viable Support DPS";

            case T3:
                return "Conditional Support DPS";

            default:
                return "Off-meta Support DPS";
        }
    }
}

