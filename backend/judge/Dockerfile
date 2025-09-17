FROM openjdk:17-slim

WORKDIR /judge

# Copy the script inside the container
COPY run.sh /judge/run.sh
RUN chmod +x /judge/run.sh

ENTRYPOINT ["/judge/run.sh"]
