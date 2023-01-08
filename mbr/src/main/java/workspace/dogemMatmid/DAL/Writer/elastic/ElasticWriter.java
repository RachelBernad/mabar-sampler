package workspace.dogemMatmid.DAL.Writer.elastic;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.BulkRequest;
import co.elastic.clients.elasticsearch.core.BulkResponse;
import co.elastic.clients.json.jackson.JacksonJsonpMapper;
import co.elastic.clients.transport.ElasticsearchTransport;
import co.elastic.clients.transport.TransportUtils;
import co.elastic.clients.transport.rest_client.RestClientTransport;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.elasticsearch.client.RestClient;
import workspace.dogemMatmid.Core.models.Data;

import javax.net.ssl.SSLContext;
import java.io.IOException;
import java.util.ArrayList;

public class ElasticWriter {
    ElasticsearchClient client;

    public ElasticWriter() {
        String fingerprint = "<certificate fingerprint>";

        SSLContext sslContext = TransportUtils
                .sslContextFromCaFingerprint(fingerprint);

        BasicCredentialsProvider credsProv = new BasicCredentialsProvider();
        credsProv.setCredentials(
                AuthScope.ANY, new UsernamePasswordCredentials("zoeops", "Zoe123456")
        );

        RestClient restClient = RestClient
                .builder(new HttpHost("3302f3ba66c44c4c97ba1d6271a2e873", 9200, "https"))
                .setHttpClientConfigCallback(hc -> hc
                        .setSSLContext(sslContext)
                        .setDefaultCredentialsProvider(credsProv)
                )
                .build();

// Create the transport and the API client
        ElasticsearchTransport transport = new RestClientTransport(restClient, new JacksonJsonpMapper());
        this.client = new ElasticsearchClient(transport);
    }

    public void write(ArrayList data, String index) throws IOException {
        BulkRequest.Builder br = new BulkRequest.Builder();

        for (Object document : data) {
            br.operations(op -> op
                    .index(idx -> idx
                            .index(index)
                            .document(document)
                    )
            );
        }

        BulkResponse result = this.client.bulk(br.build());
    }
}
