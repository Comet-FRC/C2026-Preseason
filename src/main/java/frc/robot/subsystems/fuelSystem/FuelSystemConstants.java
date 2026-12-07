package frc.robot.subsystems.fuelSystem;

public class FuelSystemConstants {

  public static final int CURRENT_LIMIT = 60;
  public static final int VOLT_COMP = 9;

  public static final int INTAKE_LAUNCHER_ID = 13;
  public static final int FEEDER_ID = 14;

  public static final int PEAK_CURRENT_LIMIT = 40;
  public static final int PEAK_CURRENT_DURATION = 1500;
  public static final int CONTINUOUS_CURRENT_LIMIT = 30;

  public static final double INTAKE_FEEDER_VOLTAGE = -12;
  public static final double INTAKE_INTAKE_VOLTAGE = 7; // 9

  public static final double LAUNCH_LAUNCHER_VOLTAGE = 12; // 7 or 8 for outreach events
  public static final double REV_LAUNCHER_TIMEOUT = 1;

  public static final double EJECT_FEEDER_VOLTAGE = 10;
  public static final double EJECT_INTAKE_VOLTAGE = -10;
}
