FROM alpine:3.20
RUN apk add --no-cache gettext
COPY dynamic.yml.template /template/dynamic.yml.template
ENTRYPOINT ["sh", "-c", "envsubst < /template/dynamic.yml.template > /output/dynamic.yml"]
