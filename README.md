# api-multiprestador

# ECR en SQA

aws ecr create-repository --repository-name api-multiprestador --region us-east-1

# launch aws cloudformation stack
aws cloudformation create-stack --stack-name api-multiprestador --template-body file://cloudformation.yaml --parameters file://cloudformation-parameters.json --region us-east-1

# URL ALB API
http://internal-alb-interno-sqa-1441819913.us-east-1.elb.amazonaws.com:30030/api-multiprestador/health-check
