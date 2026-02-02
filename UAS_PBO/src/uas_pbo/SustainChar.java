package uas_pbo;

public class SustainChar extends Character {

    public SustainChar(
            String name,
            PathType path,
            ElementType element,
            Tier tier,
            Integer rarity
    ) {
        // Role dipastikan SUSTAIN
        super(name, RoleType.SUSTAIN, path, element, tier, rarity);
    }

    // IMPLEMENTASI isMeta()
    @Override
    public boolean isMeta() {
        // Sustain masih dianggap meta sampai tier menengah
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
                return "Apex Sustain Character";

            case T1:
                return "Meta Sustain Character";

            case T2:
                return "Strong Sustain Character";

            case T3:
                return "Viable Sustain Character";

            default:
                return "Off-meta Sustain Character";
        }
    }
}

