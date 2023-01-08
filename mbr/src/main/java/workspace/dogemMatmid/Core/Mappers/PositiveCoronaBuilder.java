package workspace.dogemMatmid.Core.Mappers;

import workspace.dogemMatmid.Core.models.LabTest;
import workspace.dogemMatmid.Core.models.PositivePerson;
import workspace.dogemMatmid.Core.models.MadaReport;

import java.util.ArrayList;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class PositiveCoronaBuilder {
    public ArrayList<PositivePerson> build(ArrayList<LabTest> labTests, ArrayList<MadaReport> reports) {
        ArrayList<PositivePerson> positivePeople = new ArrayList<PositivePerson>();
        Map<String, LabTest> labTestsMap = labTests.stream().collect(Collectors.toMap(LabTest::getStickerNumber, Function.identity()));
        for (MadaReport r : reports) {
            if (labTestsMap.containsKey(r.getBarcode()) && labTestsMap.get(r.getBarcode()).getResultTestCorona().equals("1")) {
                LabTest l = labTestsMap.get(r.getBarcode());
                positivePeople.add(new PositivePerson(r.getIdNum(),r.getIdType(),r.getFirstName(),r.getLastName(),r.getCity(),r.getStreet(),r.getBuildingNumber(),r.getBarcode(),
                        l.getBirthDate(),l.getLabCode(),l.getResultDate(),r.getTakeDate(),l.getStickerNumber(), l.getResultTestCorona(),l.getVariant(),l.getTestType()));
            }
        }
        return positivePeople;
    }
}
