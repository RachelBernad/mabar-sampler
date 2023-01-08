package workspace.dogemMatmid.Core.Mappers;

import workspace.dogemMatmid.Core.models.LabTest;

import java.util.ArrayList;

public class TransformLabTestsUtil {
    public void addHealthData(ArrayList<LabTest> labTests) {
        labTests.forEach(labTest -> labTest.setHealthData());
    }
}
