package mays.alqudsi.pkg202510741;


public class CarPark {

private String ParkType;
private double ParkingTime;
private double Fees;

 public CarPark() {
this.ParkType = "None";
this.ParkingTime = 0.0;
this.Fees = 0.0;
}

public CarPark(String ParkType, double ParkingTime) {
this.ParkType = ParkType;
this.ParkingTime = ParkingTime;
CalculateFees();
}

public String getParkType() {
return ParkType;
}

public void setParkType(String ParkType) {
this.ParkType = ParkType;
}

public double getParkingTime() {
return ParkingTime;
}

public void setParkingTime(double ParkingTime) {
this.ParkingTime = ParkingTime;
CalculateFees();
}

@Override
public String toString() {
return "CarPark{" + "ParkType=" + ParkType + ", ParkingTime=" + ParkingTime + ", Fees=" + Fees + '}';
  }
public double CalculateFees() {
if ("A".equalsIgnoreCase(ParkType)) {
Fees = 3.0 * ParkingTime;
} else if ("B".equalsIgnoreCase(ParkType)) {
Fees = 2.0 * ParkingTime;
} else if ("C".equalsIgnoreCase(ParkType)) {
Fees = 1.0 * ParkingTime;
} else {
Fees = 0.0;
}
return Fees;
}


}
