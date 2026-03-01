# MHGuide-Repository

Application to collect contents of MHGuide files, select contained variants and send selected variants to Onkostar.

This application is based on the ideas of [MAF-Repository](https://github.com/CCC-MF/maf-repo).

## Supported Databases

This application needs a running supported database. Supported databases are:

* MariaDB
* PostgreSQL

## List of genes

This applications contains a list of more than 430000 genes, available from
[https://genenames.org](https://www.genenames.org/cgi-bin/download/custom?col=gd_hgnc_id&col=gd_app_sym&col=gd_prev_sym&col=gd_app_name&col=gd_pub_chrom_map&col=md_ensembl_id&status=Approved&hgnc_dbtag=on&order_by=gd_app_sym_sort&format=text&submit=submit)
.

This list of genes is available for free under
the [Creative Commons Public Domain (CC0) License](https://creativecommons.org/public-domain/cc0/).

Attention! Only the currently recognized symbol names are used.

## Build

To build an executable JAR file, run

```
./gradlew build
```

To build a docker image, run

```
./gradlew bootBuildImage
```
