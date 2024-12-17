package be.howest.adria.domain;

public record Location(double latitude, double longitude, double height) {

    @Override
    public String toString() {
        return "Location{" +
                "latitude=" + latitude +
                ", longitude=" + longitude +
                ", height=" + height +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Location location = (Location) obj;
        return Double.compare(this.latitude, location.latitude) == 0 &&
                Double.compare(this.longitude, location.longitude) == 0 &&
                Double.compare(this.height, location.height) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(latitude) + Double.hashCode(longitude) + Double.hashCode(height);
    }
}
