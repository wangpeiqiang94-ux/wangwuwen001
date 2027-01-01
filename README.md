# 日和工作台
番茄钟、待办、记事本、账本都可直接在本机使用。清理浏览器会删除本地数据。
## 开通账号和同步（项目所有者设置一次）
1. 访问 https://supabase.com/dashboard ，登录后选择 New project，创建专用项目。数据库密码自己保管。
2. 在 SQL Editor → New query 粘贴本仓库 setup.sql 全文并点击 Run。表启用了行级安全，每个登录用户只能访问自己的记录。
3. 在 Authentication → URL Configuration 将 Site URL 设为 https://wangpeiqiang94-ux.github.io/wangwuwen001/ ，启用 Email 密码注册和邮箱验证。
4. 从项目 Connect 或 Settings → API Keys 获取 Project URL 和以 sb_publishable_ 开头的 Publishable key。切勿使用 secret 或 service_role。
5. 在工作台「账号与同步」中填写这两项，注册，邮箱确认后登录。每台新设备需配置同一个项目。只连接你信任的项目。
## 每次使用
登录后先下载云端数据，再编辑，结束后上传。首次没有云端数据可直接上传。上传包括当前浏览器的待办、导航、天气城市、笔记和账单，计时器仅本机使用。下载替换本机内容，请先备份。两台设备同时编辑时版本冲突会拒绝上传，不自动合并。
退出会结束登录，保留本地数据。仅在个人设备使用，切换账号前请注意本机数据共用。云端由项目管理员管理，不提供端到端加密。
