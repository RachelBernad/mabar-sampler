package workspace.dogemMatmid.DataTransfomation;

import workspace.dogemMatmid.DataStructures.LabTest;

import java.util.ArrayList;

public class TransformLabTestsUtil {
    public void addHealthData(ArrayList<LabTest> labTests) {
        labTests.forEach(labTest -> labTest.setHealthData());
    }
}
