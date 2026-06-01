import React, { useState } from 'react';
import { Layout, Typography } from 'antd';
import SqlFormatter from './components/SqlFormatter';
import './App.css';

const { Header, Content, Footer } = Layout;
const { Title } = Typography;

function App() {
  return (
    <Layout className="app-layout">
      <Header className="app-header">
        <Title level={2} style={{ color: 'white', margin: 0 }}>
          SQL格式化工具
        </Title>
      </Header>
      <Content className="app-content">
        <SqlFormatter />
      </Content>
      <Footer className="app-footer">
        SQL格式化工具 ©2024
      </Footer>
    </Layout>
  );
}

export default App;
