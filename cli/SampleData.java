package cli;

import Model.ClientRole;
import Model.ListingPurpose;
import Model.RealEstateCompany;

public class SampleData {
    public static void load(RealEstateCompany company) {
        company.registerZone("Z1", "Mushroom Kingdom", true, 20, 0.10);
        company.registerZone("Z2", "New Donk City", true, 30, 0.10);
        company.registerZone("Z3", "Bowser's Kingdom", false, 0, 0);

        company.registerClient("O1", ClientRole.OWNER, "Peach", "peach@castle.com", "250-555-0101", "1 Castle Road");
        company.registerClient("O2", ClientRole.OWNER, "Mario", "mario@mushroom.com", "250-555-0102", "2 Mushroom Lane");
        company.registerClient("O3", ClientRole.OWNER, "Wario", "wario@garlic.com", "250-555-0103", "9 Lava Street");

        company.registerClient("T1", ClientRole.TENANT, "Luigi", "luigi@mushroom.com", "250-555-0201", "3 Green Street");
        company.registerClient("T2", ClientRole.TENANT, "Yoshi", "yoshi@island.com", "250-555-0202", "4 Yoshi Island");
        company.registerClient("T3", ClientRole.TENANT, "Daisy", "daisy@flower.com", "250-555-0203", "5 Daisy Garden");

        company.registerHouse("H1", "1 Castle Road", "Toad Town", "Z1", "O1", 300, 6, ListingPurpose.SALE, 500000);
        company.registerHouse("H2", "2 Mushroom Lane", "Toad Town", "Z1", "O2", 90, 2, ListingPurpose.RENT, 1500);
        company.registerHouse("H3", "9 Lava Street", "Bowser Land", "Z3", "O3", 70, 2, ListingPurpose.RENT, 900);

        company.registerBuilding("B1", "50 Jumpman Avenue", "New Donk City", "Z2");
        company.registerApartment("B1", "A1", "101", 1, "Z2", "O3", 50, 1, ListingPurpose.RENT, 1200);
        company.registerApartment("B1", "A2", "202", 2, "Z2", "O1", 65, 2, ListingPurpose.BOTH, 180000);
    }
}
