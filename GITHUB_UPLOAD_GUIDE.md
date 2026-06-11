# Guia rápido para publicar no GitHub

1. Cria um repositório vazio no GitHub.
2. Não adiciones README, .gitignore nem licença no GitHub.
3. Abre o terminal nesta pasta.
4. Executa:

```bash
git init
git add .
git commit -m "Initial portfolio upload"
git branch -M main
git remote add origin https://github.com/Jnunoassuncao/urbanwheels-css.git
git push -u origin main
```

Se escolheres outro nome para o repositório, altera o URL do `git remote add origin`.

Depois de publicar, podes remover este ficheiro:

```bash
git rm GITHUB_UPLOAD_GUIDE.md
git commit -m "Remove upload guide"
git push
```
