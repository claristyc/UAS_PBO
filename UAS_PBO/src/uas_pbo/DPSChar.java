package uas_pbo;

public class DPSChar extends Character {
    public DPSChar(
            String name,
            PathType path,
            ElementType element,
            Tier tier,
            Integer rarity
    ) {
        // RoleType.DPS dipaksa dari sini
        super(name, RoleType.DPS, path, element, tier, rarity);
    }

    // IMPLEMENTASI isMeta()
    @Override
    public boolean isMeta() {
        // DPS hanya dianggap meta jika tier tinggi
        return getTier() == Tier.T0
            || getTier() == Tier.T0_5
            || getTier() == Tier.T1;
    }

    // IMPLEMENTASI checkMetaStatus()
    @Override
    public String checkMetaStatus() {
        switch (getTier()) {
            case T0:
            case T0_5:
                return "Apex DPS";

            case T1:
                return "Meta DPS";

            case T2:
                return "Conditional DPS";

            default:
                return "Off-meta DPS";
        }
    }
}

