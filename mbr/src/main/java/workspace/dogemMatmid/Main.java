package workspace.dogemMatmid;

import workspace.dogemMatmid.Core.PipelineManager;

import java.io.IOException;


public class Main {
    public static void main(String[] args) {
        PipelineManager pipelineManager = new PipelineManager();
        pipelineManager.Build();
        pipelineManager.Run(null);
    }
}
