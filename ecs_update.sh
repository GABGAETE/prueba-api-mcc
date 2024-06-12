#!/bin/bash

# This script is used to update the ECS service with the new task definition


## Step 1 Build and Push Docker Image

LABEL=latest
ECR_URL=891377390934.dkr.ecr.us-east-1.amazonaws.com
DEPLOY_NAME=api-multiprestador
aws ecr get-login-password --region us-east-1 | docker login --username AWS --password-stdin $ECR_URL
docker build -t $DEPLOY_NAME .
docker tag $DEPLOY_NAME:$LABEL $ECR_URL/$DEPLOY_NAME:$LABEL
docker push $ECR_URL/$DEPLOY_NAME:$LABEL

## Step 2 Update ECS Service

TASK_FAMILY=${DEPLOY_NAME}
SERVICE_NAME=${DEPLOY_NAME}
ECS_CLUSTER=${DEPLOY_NAME}
aws ecs register-task-definition --family ${TASK_FAMILY} --cli-input-json file://ecs-task-definition.json  >log-register-task.txt
TASK_REVISION=$(aws ecs describe-task-definition --task-definition ${TASK_FAMILY}  | egrep "revision" | tr "/" " " | awk '{print $2}' | sed 's/,$//')
echo ${ECS_CLUSTER}' >> '${SERVICE_NAME}' >> '${TASK_FAMILY}':'${TASK_REVISION}
aws ecs update-service --cluster ${ECS_CLUSTER} --service ${SERVICE_NAME} --task-definition ${TASK_FAMILY}:${TASK_REVISION} --desired-count 2  >log-update-service.txt

# aws ecr create-repository --repository-name front-contenedor --region us-east-1 