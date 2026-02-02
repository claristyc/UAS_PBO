package uas_pbo;

public class AmplifierChar extends Character {

    public AmplifierChar(
            String name,
            PathType path,
            ElementType element,
            Tier tier,
            Integer rarity
    ) {
        // Role dipastikan AMPLIFIER
        super(name, RoleType.AMPLIFIER, path, element, tier, rarity);
    }

    // IMPLEMENTASI isMeta()
    @Override
    public boolean isMeta() {
        // Amplifier masih dianggap meta sampai tier menengah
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
                return "Apex Amplifier Character";

            case T1:
                return "Meta Amplifier Character";

            case T2:
                return "Strong Amplifier Character";

            case T3:
                return "Viable Amplifier Character";

            default:
                return "Off-meta Amplifier Character";
        }
    }
}

