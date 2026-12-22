# AWS DevOps CI/CD Pipeline with Jenkins, SonarQube, Docker, Ansible & Kubernetes

## Project Overview

This project demonstrates an end-to-end CI/CD pipeline built on AWS to automate application building, testing, code quality analysis, containerization, and deployment to a remote Kubernetes cluster.

The pipeline is triggered automatically whenever code changes are pushed to the GitHub repository.

Jenkins orchestrates the CI/CD workflow, Maven handles application building and testing, SonarQube performs static code analysis, Docker packages the application, and Ansible automates deployment to a separate Kubernetes server running k3s.

## Architecture

**CI/CD Workflow:**

GitHub → Jenkins → Maven → SonarQube → Docker Hub → Ansible → Kubernetes

## Architecture Diagram

![AWS DevOps CI/CD Architecture](docs/architecture.png)

## Project Screenshots

### 1. CI/CD Architecture

![Architecture](docs/architecture.png)

### 2. Jenkins Pipeline

![Jenkins Pipeline](docs/jenkins-pipeline.png)

### 3. SonarQube Quality Gate

![SonarQube Quality Gate](docs/sonarqube-quality-gate.png)

### 4. Docker Hub Repository

![Docker Hub Repository](docs/dockerhub-repository.png)

### 5. Kubernetes Deployment

![Kubernetes Pods](docs/kubernetes-pods.png)

### 6. Application Running

![Application Running](docs/application-running.png)

## Technology Stack

| Category | Technology |
|---|---|
| Cloud Platform | AWS EC2 |
| Operating System | Amazon Linux 2023 |
| Source Code Management | Git & GitHub |
| CI/CD Automation | Jenkins |
| Build Tool | Apache Maven |
| Programming Language | Java 21 |
| Code Quality | SonarQube Community |
| Containerization | Docker |
| Container Registry | Docker Hub |
| Configuration Management | Ansible |
| Container Orchestration | Kubernetes (k3s) |
| Application Exposure | Kubernetes NodePort |

## Infrastructure

The project uses two separate AWS EC2 instances:

**1. Jenkins CI Server**
- Hosts Jenkins automation server.
- Executes Maven build and unit tests.
- Performs SonarQube code analysis and Quality Gate validation.
- Builds and pushes Docker images to Docker Hub.
- Uses Ansible to deploy the application remotely.

**2. Kubernetes Server**
- Runs a lightweight Kubernetes cluster using k3s.
- Receives deployment instructions from Jenkins through Ansible over SSH.
- Runs the application using 5 Kubernetes replicas.
- Exposes the application through a NodePort Service.

## CI/CD Pipeline Stages

1. **Source Code Checkout**  
   Jenkins retrieves the latest source code from GitHub.

2. **Build & Test**  
   Maven compiles the Java application, executes unit tests, and packages the application into a JAR file.

3. **SonarQube Analysis**  
   Source code is analyzed to evaluate code quality and identify potential issues.

4. **Quality Gate**  
   Jenkins waits for the SonarQube Quality Gate result before continuing.

5. **Docker Build & Push**  
   Jenkins builds a Docker image and pushes it to Docker Hub using the Jenkins build number as the image tag.

6. **Deploy to Kubernetes**  
   Ansible connects to the remote Kubernetes server through SSH, applies Kubernetes manifests, and updates the application image.

7. **Deployment Verification**  
   Ansible waits for the Kubernetes rollout to complete and checks the Pod status.

## Kubernetes Configuration

- Deployment name: `aws-devops-app`
- Replicas: 5
- Container port: 8080
- Service type: NodePort
- NodePort: 30080
- Container image: `teguhhwb/aws-devops-cicd-demo`

## Application Result

The deployed application returns:

```text
Hello from AWS DevOps CI/CD Pipeline!!
```

## Repository Structure

```text
.
├── Jenkinsfile
├── Dockerfile
├── pom.xml
├── src/
├── k8s/
│   ├── deployment.yaml
│   └── service.yaml
├── ansible/
│   └── deploy-app.yml
└── docs/
```

## Key DevOps Practices Demonstrated

- Automated CI/CD pipeline triggered by GitHub Webhooks.
- Automated Maven build and unit testing.
- Static code analysis and Quality Gate integration.
- Docker image versioning using Jenkins build numbers.
- Remote deployment using Ansible over SSH.
- Kubernetes Deployment and Service management.
- Application deployment verification through Kubernetes rollout status.

## Project Limitations

This is a hands-on DevOps learning project running on AWS EC2.

The Kubernetes environment currently uses a single-node k3s cluster with five application replicas. Multiple replicas demonstrate Kubernetes workload management but do not provide node-level high availability.

## Future Improvements

- Implement Kubernetes multi-node architecture.
- Add monitoring using Prometheus and Grafana.
- Integrate centralized logging.
- Implement HTTPS and secure ingress.
- Add automated rollback and deployment strategies.
- Improve infrastructure provisioning using Terraform.

## Author

**Teguh Wibowo**

AWS | DevOps | CI/CD | Jenkins | Docker | Kubernetes | Ansible

This repository documents a practical implementation of an automated DevOps workflow using AWS cloud infrastructure.
