package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Address {
    private int streetNumber;
    private String street;
    private String city;
    private Province province;
    private String postalCode;

    public enum Province {
        AB, BC, MB, NL, NS, ON, PE, NB, SK, QC
    }

    /**
     * checks if a given postal code is valid
     * @param postalCode thr given postal code
     * @return true if it is, false if it isn't
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < postalCode.length(); i++) {
            if (i % 2 == 0 && !Character.isLetter(postalCode.charAt(i))) {
                return false;
            }
            if (i % 2 != 0 && !Character.isDigit(postalCode.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public Address(int streetNumber, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNumber = streetNumber;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNumber = 0;
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * sets given postal code to uppercase
     * @param postalCode given postal code
     */
    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }
}
