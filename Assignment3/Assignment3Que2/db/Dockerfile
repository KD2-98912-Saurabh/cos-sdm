FROM 192.168.50.45:5000/mysql
ENV MYSQL_ROOT_PASSWORD=manager
VOLUME ["/var/lib/mysql"]
COPY db.sql /docker-entrypoint-initdb.d
