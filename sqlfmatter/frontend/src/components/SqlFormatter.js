import React, { useState } from 'react';
import { Card, Input, Button, message, Row, Col, Space, Tooltip } from 'antd';
import { CopyOutlined, ClearOutlined, FormatPainterOutlined } from '@ant-design/icons';
import axios from 'axios';

const { TextArea } = Input;

const SqlFormatter = () => {
  const [inputSql, setInputSql] = useState('');
  const [formattedSql, setFormattedSql] = useState('');
  const [loading, setLoading] = useState(false);

  // 格式化SQL
  const handleFormat = async () => {
    if (!inputSql.trim()) {
      message.warning('请输入SQL语句');
      return;
    }

    setLoading(true);
    try {
      const response = await axios.post('http://localhost:8080/api/sql/format', {
        sql: inputSql
      });

      if (response.data.success) {
        setFormattedSql(response.data.data);
        message.success('格式化成功');
      } else {
        message.error(response.data.message || '格式化失败');
      }
    } catch (error) {
      message.error('请求失败，请确保后端服务已启动');
      console.error('格式化错误:', error);
    } finally {
      setLoading(false);
    }
  };

  // 复制到剪贴板
  const handleCopy = async () => {
    if (!formattedSql) {
      message.warning('没有可复制的内容');
      return;
    }

    try {
      await navigator.clipboard.writeText(formattedSql);
      message.success('已复制到剪贴板');
    } catch (err) {
      // 降级方案
      const textArea = document.createElement('textarea');
      textArea.value = formattedSql;
      document.body.appendChild(textArea);
      textArea.select();
      document.execCommand('copy');
      document.body.removeChild(textArea);
      message.success('已复制到剪贴板');
    }
  };

  // 清空内容
  const handleClear = () => {
    setInputSql('');
    setFormattedSql('');
  };

  // 示例SQL
  const exampleSql = "SELECT id, username, email, phone, address, city, state, zip_code, country, created_at, updated_at, status, role, department FROM users WHERE status = 'active' AND role = 'admin' ORDER BY created_at DESC LIMIT 100";

  const handleExample = () => {
    setInputSql(exampleSql);
  };

  return (
    <div className="sql-formatter-container">
      <Card className="formatter-card">
        <Row gutter={[24, 24]}>
          <Col xs={24} lg={12}>
            <div className="section-title">输入SQL语句</div>
            <TextArea
              className="sql-textarea"
              value={inputSql}
              onChange={(e) => setInputSql(e.target.value)}
              placeholder="请输入需要格式化的SQL语句..."
              autoSize={{ minRows: 10, maxRows: 20 }}
            />
          </Col>
          <Col xs={24} lg={12}>
            <div className="section-title">格式化结果</div>
            <div className="formatted-output">
              {formattedSql || '格式化后的SQL将显示在这里...'}
            </div>
          </Col>
        </Row>

        <div className="button-group">
          <Space>
            <Button
              type="primary"
              icon={<FormatPainterOutlined />}
              onClick={handleFormat}
              loading={loading}
              size="large"
            >
              格式化
            </Button>
            <Button
              icon={<CopyOutlined />}
              onClick={handleCopy}
              size="large"
            >
              复制结果
            </Button>
            <Button
              icon={<ClearOutlined />}
              onClick={handleClear}
              size="large"
            >
              清空
            </Button>
            <Button
              type="dashed"
              onClick={handleExample}
              size="large"
            >
              示例SQL
            </Button>
          </Space>
        </div>
      </Card>

      <Card style={{ marginTop: 24 }} className="formatter-card">
        <div className="section-title">格式化规则说明</div>
        <ul style={{ paddingLeft: 20 }}>
          <li>查询字段每行显示5个</li>
          <li>SQL关键字（如 SELECT、FROM、WHERE 等）右对齐</li>
          <li>自动识别并格式化 JOIN、GROUP BY、ORDER BY 等子句</li>
        </ul>
      </Card>
    </div>
  );
};

export default SqlFormatter;
