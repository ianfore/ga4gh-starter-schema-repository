package org.ga4gh.schema.provider;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.ga4gh.schema.model.Namespace;

public class SchemaManager {
      private static final String DEFAULT_SERVER = "http://localCatalog";

	  private Map<String, SchemaProvider> providers;
	  private List<Namespace> namespaces;

	  public SchemaManager() {
	    
	    providers = new HashMap<>();
	    namespaces = new ArrayList<>();
	    
		Namespace ns1 = new Namespace(DEFAULT_SERVER, "dbGaP", "https://ncbi.nlm.gov");
		providers.put(ns1.getNamespaceName(), new DbGaPSchemaProvider(ns1.getNamespaceName()));
		
		Namespace ns2 = new Namespace(DEFAULT_SERVER, "gks-core", "https://github.com/ga4gh/gks-core");
		providers.put(ns2.getNamespaceName(), new GitHubSchemaProvider(ns2.getNamespaceName(),"ga4gh/gks-core", "schema/gks-core/json"));
		
		Namespace ns5 = new Namespace(DEFAULT_SERVER, "vrs", "https://github.com/ga4gh/vrs");
		providers.put(ns5.getNamespaceName(), new GitHubSchemaProvider(ns5.getNamespaceName(), "ga4gh/vrs", "schema/vrs/json"));
		
		Namespace ns3 = new Namespace(DEFAULT_SERVER, "dataconnect-demo", "https://localhost");
		providers.put(ns3.getNamespaceName(), new FileDataModelSupplier(ns3.getNamespaceName(), "/models"));
		
		Namespace ns4 = new Namespace(DEFAULT_SERVER, "expt-metadata", "https://localhost");
		providers.put(ns4.getNamespaceName(), new FileDataModelSupplier(ns4.getNamespaceName(), "/sra_schemas"));
		
	    namespaces.add(ns1);
	    namespaces.add(ns2);
	    namespaces.add(ns3);
	    namespaces.add(ns4);
	    namespaces.add(ns5);
	  }
	  
	  public SchemaProvider getProvider(String namespace) {
		  return providers.get(namespace);
	  }
	  
	  public List<Namespace> getNamespaces() {
		  return namespaces;
	  }
}
